package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.text.Text;

/** A elimination rule as the elimination team keeps it. */
public final class EliminationRule {
    private String code;
    private final String name;
    private int priority;
    private final boolean pinned;
    private final boolean archived;
    private String description;
    private final int limit;
    private final double ratio;
    private final double minimum;
    private String summary;
    private final int capacity;
    private EliminationRuleStatus status;

    public EliminationRule(
            String code,
            String name,
            int priority,
            boolean pinned,
            boolean archived,
            String description,
            int limit,
            double ratio,
            double minimum,
            String summary,
            int capacity,
            EliminationRuleStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.pinned = pinned;
        this.archived = archived;
        this.description = description;
        this.limit = limit;
        this.ratio = ratio;
        this.minimum = minimum;
        this.summary = summary;
        this.capacity = capacity;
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

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getLimit() {
        return limit;
    }

    public double getRatio() {
        return ratio;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getCapacity() {
        return capacity;
    }

    public EliminationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationRuleStatus status) {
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

    public boolean canMoveTo(EliminationRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == EliminationRuleStatus.APPROVED || next == EliminationRuleStatus.REJECTED;
            }
            case APPROVED -> {
                return next == EliminationRuleStatus.REJECTED || next == EliminationRuleStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == EliminationRuleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(EliminationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) limit - minimum) * 100.0) / 100.0;
    }

    public EliminationRule copy() {
        return new EliminationRule(
                code,
                name,
                priority,
                pinned,
                archived,
                description,
                limit,
                ratio,
                minimum,
                summary,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
