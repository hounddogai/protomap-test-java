package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.text.Text;

/** One consolidation mapping, with what the planners need to act on it. */
public final class ConsolidationMapping {
    private final String code;
    private final String name;
    private final int limit;
    private final int quantity;
    private final double amount;
    private final int graceDays;
    private final double score;
    private final double approvalLimit;
    private final double weight;
    private ConsolidationMappingStatus status;

    public ConsolidationMapping(
            String code,
            String name,
            int limit,
            int quantity,
            double amount,
            int graceDays,
            double score,
            double approvalLimit,
            double weight,
            ConsolidationMappingStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.quantity = quantity;
        this.amount = amount;
        this.graceDays = graceDays;
        this.score = score;
        this.approvalLimit = approvalLimit;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAmount() {
        return amount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getScore() {
        return score;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getWeight() {
        return weight;
    }

    public ConsolidationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationMappingStatus status) {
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

    public boolean canMoveTo(ConsolidationMappingStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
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
                return next == ConsolidationMappingStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedValue() {
        return Math.round(((double) graceDays - approvalLimit) * 100.0) / 100.0;
    }

    public ConsolidationMapping copy() {
        return new ConsolidationMapping(
                code,
                name,
                limit,
                quantity,
                amount,
                graceDays,
                score,
                approvalLimit,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
