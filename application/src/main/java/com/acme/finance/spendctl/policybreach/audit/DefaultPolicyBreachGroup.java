package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.text.Text;

/** The record of a default policy breach group and its current status. */
public final class DefaultPolicyBreachGroup {
    private final String code;
    private final String label;
    private final double score;
    private final String name;
    private final String source;
    private final int durationMinutes;
    private int createdAt;
    private DefaultPolicyBreachGroupStatus status;

    public DefaultPolicyBreachGroup(
            String code,
            String label,
            double score,
            String name,
            String source,
            int durationMinutes,
            int createdAt,
            DefaultPolicyBreachGroupStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.name = name;
        this.source = source;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public DefaultPolicyBreachGroupStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultPolicyBreachGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultPolicyBreachGroupStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == DefaultPolicyBreachGroupStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == DefaultPolicyBreachGroupStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultPolicyBreachGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default policy breach group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveLoad() {
        return Math.round((score + (double) durationMinutes) * 100.0) / 100.0;
    }

    public DefaultPolicyBreachGroup copy() {
        return new DefaultPolicyBreachGroup(code, label, score, name, source, durationMinutes, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
