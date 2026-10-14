package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.text.Text;

/** One batched contract forecast, with what the planners need to act on it. */
public final class BatchedContractForecast {
    private final String code;
    private String name;
    private final double minimum;
    private final String glAccount;
    private String label;
    private final String entityCode;
    private int durationMinutes;
    private final double threshold;
    private final int batchSize;
    private BatchedContractForecastStatus status;

    public BatchedContractForecast(
            String code,
            String name,
            double minimum,
            String glAccount,
            String label,
            String entityCode,
            int durationMinutes,
            double threshold,
            int batchSize,
            BatchedContractForecastStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.glAccount = glAccount;
        this.label = label;
        this.entityCode = entityCode;
        this.durationMinutes = durationMinutes;
        this.threshold = threshold;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public BatchedContractForecastStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedContractForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedContractForecastStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == BatchedContractForecastStatus.REJECTED || next == BatchedContractForecastStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedContractForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched contract forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double netTotal() {
        return Math.round((threshold - (double) batchSize) * 100.0) / 100.0;
    }

    public BatchedContractForecast copy() {
        return new BatchedContractForecast(
                code,
                name,
                minimum,
                glAccount,
                label,
                entityCode,
                durationMinutes,
                threshold,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
