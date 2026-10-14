package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One covenant budget, with what the planners need to act on it. */
public final class CovenantBudget {
    private String code;
    private String title;
    private final Map<String, String> attributes;
    private final String timezone;
    private final int priority;
    private final int capacity;
    private final double score;
    private final double maximum;
    private int updatedAt;
    private final double taxRate;
    private CovenantBudgetStatus status;

    public CovenantBudget(
            String code,
            String title,
            Map<String, String> attributes,
            String timezone,
            int priority,
            int capacity,
            double score,
            double maximum,
            int updatedAt,
            double taxRate,
            CovenantBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.timezone = timezone;
        this.priority = priority;
        this.capacity = capacity;
        this.score = score;
        this.maximum = maximum;
        this.updatedAt = updatedAt;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getPriority() {
        return priority;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getScore() {
        return score;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public CovenantBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CovenantBudgetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CovenantBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netTotal() {
        return Math.round(taxRate * (double) updatedAt * 100.0) / 100.0;
    }

    public CovenantBudget copy() {
        return new CovenantBudget(
                code,
                title,
                attributes,
                timezone,
                priority,
                capacity,
                score,
                maximum,
                updatedAt,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
