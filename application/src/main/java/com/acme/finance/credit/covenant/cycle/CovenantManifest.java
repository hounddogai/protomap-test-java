package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a covenant manifest and its current status. */
public final class CovenantManifest {
    private String code;
    private String name;
    private double budget;
    private int batchSize;
    private double maximum;
    private final double score;
    private CovenantManifestStatus status;

    public CovenantManifest(
            String code,
            String name,
            double budget,
            int batchSize,
            double maximum,
            double score,
            CovenantManifestStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.batchSize = batchSize;
        this.maximum = maximum;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getScore() {
        return score;
    }

    public CovenantManifestStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantManifestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == CovenantManifestStatus.RUNNING || next == CovenantManifestStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netTotal() {
        return Math.round(score * maximum * 100.0) / 100.0;
    }

    public CovenantManifest copy() {
        return new CovenantManifest(code, name, budget, batchSize, maximum, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
