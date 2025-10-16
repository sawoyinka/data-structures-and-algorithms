package seamfinding;

import seamfinding.energy.EnergyFunction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Dynamic programming implementation of the {@link SeamFinder} interface.
 *
 * @see SeamFinder
 */
public class DynamicProgrammingSeamFinder implements SeamFinder {

    @Override
    public List<Integer> findHorizontal(Picture picture, EnergyFunction f) {
        double[][] cost = new double[picture.width()][picture.height()];
        for (int i = 0; i < picture.height(); i++) {
            cost[0][i] = f.apply(picture, 0, i);
        }

        for (int i = 0; i < picture.width(); i++){
            for (int j = 0; j < picture.height(); j++ ) {
                double currentEnergy = f.apply(picture, i, j);
                double minPredecessorCost = Double.POSITIVE_INFINITY;

                if (j > 0) { // left-up neighbor
                    minPredecessorCost = Math.min(minPredecessorCost, cost[i - 1][j - 1]);
                }
                minPredecessorCost = Math.min(minPredecessorCost, cost[i - 1][j]);
                if (j < picture.height() - 1) {
                    minPredecessorCost = Math.min(minPredecessorCost, cost[i - 1][j + 1]);
                }

                cost[i][j] = currentEnergy + minPredecessorCost;
            }
        }

        int width = picture.width();
        int height = picture.height();

        int minY = 0;
        for (int y = 1; y < height; y++) {
            if (cost[width - 1][y] < cost[width - 1][minY]) {
                minY = y;
            }
        }

        List<Integer> seam = new ArrayList<>();
        seam.add(minY);

        int currentX = width - 1;
        int currentY = minY;

        while (currentX > 0) {
            int prevY = currentY;
            double minEnergy = cost[currentX - 1][currentY];

            if (currentY > 0 && cost[currentX - 1][currentY - 1] < minEnergy) {
                minEnergy = cost[currentX - 1][currentY - 1];
                prevY = curpublic class DynamicProgrammingSeamFinder implements SeamFinder {

                    @Override
                    public List<Integer> findHorizontal(Picture picture, EnergyFunction f) {
                        double[][] cost = new double[picture.width()][picture.height()];
                        for (int i = 0; i < picture.height(); i++) {
                            cost[0][i] = f.apply(picture, 0, i);
                        }

                        for (int i = 0; i < picture.width(); i++){
                            for (int j = 0; j < picture.height(); j++ ) {
                                double currentEnergy = f.apply(picture, i, j);
                                double minPredecessorCost = Double.POSITIVE_INFINITY;

                                if (j > 0) { // left-up neighbor
                                    minPredecessorCost = Math.min(minPredecessorCost, cost[i - 1][j - 1]);
                                }
                                minPredecessorCost = Math.min(minPredecessorCost, cost[i - 1][j]);
                                if (j < picture.height() - 1) {
                                    minPredecessorCost = Math.min(minPredecessorCost, cost[i - 1][j + 1]);
                                }

                                cost[i][j] = currentEnergy + minPredecessorCost;
                            }
                        }

                        int width = picture.width();
                        int height = picture.height();

                        int minY = 0;
                        for (int y = 1; y < height; y++) {
                            if (cost[width - 1][y] < cost[width - 1][minY]) {
                                minY = y;
                            }
                        }

                        List<Integer> seam = new ArrayList<>();
                        seam.add(minY);

                        int currentX = width - 1;
                        int currentY = minY;

                        while (currentX > 0) {
                            int prevY = currentY;
                            double minEnergy = cost[currentX - 1][currentY];

                            if (currentY > 0 && cost[currentX - 1][currentY - 1] < minEnergy) {
                                minEnergy = cost[currentX - 1][currentY - 1];
                                prevY = currentY - 1; // Move up
                            }
                            if (currentY < height - 1 && cost[currentX - 1][currentY + 1] < minEnergy) {
                                minEnergy = cost[currentX - 1][currentY + 1];
                                prevY = currentY + 1; // Move down
                            }

                            seam.add(prevY);
                            currentY = prevY;
                            currentX--;
                        }

                        Collections.reverse(seam);
                        return seam;
                    }
                }
                rentY - 1; // Move up
            }
            if (currentY < height - 1 && cost[currentX - 1][currentY + 1] < minEnergy) {
                minEnergy = cost[currentX - 1][currentY + 1];
                prevY = currentY + 1; // Move down
            }

            seam.add(prevY);
            currentY = prevY;
            currentX--;
        }

        Collections.reverse(seam);
        return seam;
    }
}
