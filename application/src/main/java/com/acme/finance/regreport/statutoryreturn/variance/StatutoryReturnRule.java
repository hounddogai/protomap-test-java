package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.text.Text;

/** A statutory return rule as the statutory return team keeps it. */
public final class StatutoryReturnRule {
    private final String code;
    private final String name;
    private int revision;
    private final double weight;
    private final boolean visible;
    private final String ownerId;
    private final String category;
    private int expiresAt;
    private final String counterparty;
    private StatutoryReturnRuleStatus status;

    public StatutoryReturnRule(
            String code,
            String name,
            int revision,
            double weight,
            boolean visible,
            String ownerId,
            String category,
            int expiresAt,
            String counterparty,
            StatutoryReturnRuleStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.weight = weight;
        this.visible = visible;
        this.ownerId = ownerId;
        this.category = category;
        this.expiresAt = expiresAt;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getCategory() {
        return category;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public StatutoryReturnRuleStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnRuleStatus status) {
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

    public boolean canMoveTo(StatutoryReturnRuleStatus next) {
        switch (status) {
            case NEW -> {
                return next == StatutoryReturnRuleStatus.RUNNING || next == StatutoryReturnRuleStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == StatutoryReturnRuleStatus.FAILED;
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

    public void moveTo(StatutoryReturnRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "statutory return rule", code);
    }

    public double weightedValue() {
        return Math.round((double) expiresAt * weight * 100.0) / 100.0;
    }

    public StatutoryReturnRule copy() {
        return new StatutoryReturnRule(
                code,
                name,
                revision,
                weight,
                visible,
                ownerId,
                category,
                expiresAt,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
