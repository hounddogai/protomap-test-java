package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.text.Text;

/** A withholding request as the withholding team keeps it. */
public final class WithholdingRequest {
    private final String code;
    private String name;
    private final double amount;
    private final double floorValue;
    private int limit;
    private final double score;
    private final int tenorDays;
    private final int batchSize;
    private final double cost;
    private final String counterparty;
    private final double exposure;
    private WithholdingRequestStatus status;

    public WithholdingRequest(
            String code,
            String name,
            double amount,
            double floorValue,
            int limit,
            double score,
            int tenorDays,
            int batchSize,
            double cost,
            String counterparty,
            double exposure,
            WithholdingRequestStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.floorValue = floorValue;
        this.limit = limit;
        this.score = score;
        this.tenorDays = tenorDays;
        this.batchSize = batchSize;
        this.cost = cost;
        this.counterparty = counterparty;
        this.exposure = exposure;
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

    public double getAmount() {
        return amount;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getScore() {
        return score;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getCost() {
        return cost;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getExposure() {
        return exposure;
    }

    public WithholdingRequestStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingRequestStatus status) {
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

    public boolean canMoveTo(WithholdingRequestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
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

    public void moveTo(WithholdingRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "withholding request", code);
    }

    public double projectedTotal() {
        return Math.round((double) tenorDays * (double) limit * 100.0) / 100.0;
    }

    public WithholdingRequest copy() {
        return new WithholdingRequest(
                code,
                name,
                amount,
                floorValue,
                limit,
                score,
                tenorDays,
                batchSize,
                cost,
                counterparty,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
