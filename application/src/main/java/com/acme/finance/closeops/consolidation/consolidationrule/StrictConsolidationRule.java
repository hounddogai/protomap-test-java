package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.text.Text;

/** A strict consolidation rule as the consolidation team keeps it. */
public final class StrictConsolidationRule {
    private final String code;
    private String title;
    private final boolean archived;
    private final int valueDate;
    private int attempts;
    private StrictConsolidationRuleStatus status;

    public StrictConsolidationRule(
            String code,
            String title,
            boolean archived,
            int valueDate,
            int attempts,
            StrictConsolidationRuleStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.valueDate = valueDate;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public StrictConsolidationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(StrictConsolidationRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictConsolidationRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StrictConsolidationRuleStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictConsolidationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict consolidation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedExposure() {
        return Math.round((double) attempts * (double) valueDate * 100.0) / 100.0;
    }

    public StrictConsolidationRule copy() {
        return new StrictConsolidationRule(code, title, archived, valueDate, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
