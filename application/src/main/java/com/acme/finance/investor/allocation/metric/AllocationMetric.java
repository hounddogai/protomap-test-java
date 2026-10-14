package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.text.Text;

/** A allocation metric. Its code is unique within a tenant. */
public final class AllocationMetric {
    private String code;
    private String name;
    private final boolean pinned;
    private double score;
    private final String counterparty;
    private final String category;
    private final int retries;
    private AllocationMetricStatus status;

    public AllocationMetric(
            String code,
            String name,
            boolean pinned,
            double score,
            String counterparty,
            String category,
            int retries,
            AllocationMetricStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.score = score;
        this.counterparty = counterparty;
        this.category = category;
        this.retries = retries;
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

    public boolean isPinned() {
        return pinned;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCategory() {
        return category;
    }

    public int getRetries() {
        return retries;
    }

    public AllocationMetricStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationMetricStatus status) {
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

    public boolean canMoveTo(AllocationMetricStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == AllocationMetricStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AllocationMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedValue() {
        return Math.round((score - (double) retries) * 100.0) / 100.0;
    }

    public AllocationMetric copy() {
        return new AllocationMetric(code, name, pinned, score, counterparty, category, retries, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
