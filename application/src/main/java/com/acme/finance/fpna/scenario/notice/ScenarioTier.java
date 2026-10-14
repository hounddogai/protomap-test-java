package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.text.Text;

/** One scenario tier, with what the planners need to act on it. */
public final class ScenarioTier {
    private final String code;
    private final String label;
    private int createdAt;
    private final boolean archived;
    private final String ledgerCode;
    private final String summary;
    private final double discount;
    private final double cost;
    private ScenarioTierStatus status;

    public ScenarioTier(
            String code,
            String label,
            int createdAt,
            boolean archived,
            String ledgerCode,
            String summary,
            double discount,
            double cost,
            ScenarioTierStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.archived = archived;
        this.ledgerCode = ledgerCode;
        this.summary = summary;
        this.discount = discount;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getSummary() {
        return summary;
    }

    public double getDiscount() {
        return discount;
    }

    public double getCost() {
        return cost;
    }

    public ScenarioTierStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScenarioTierStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ScenarioTierStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedLoad() {
        return Math.round((discount + cost) * 100.0) / 100.0;
    }

    public ScenarioTier copy() {
        return new ScenarioTier(code, label, createdAt, archived, ledgerCode, summary, discount, cost, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
