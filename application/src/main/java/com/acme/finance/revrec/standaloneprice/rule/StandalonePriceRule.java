package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.text.Text;

/** A standalone price rule. Its code is unique within a tenant. */
public final class StandalonePriceRule {
    private String code;
    private String title;
    private int endsAt;
    private final int batchSize;
    private final double weight;
    private final String ownerId;
    private StandalonePriceRuleStatus status;

    public StandalonePriceRule(
            String code,
            String title,
            int endsAt,
            int batchSize,
            double weight,
            String ownerId,
            StandalonePriceRuleStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.batchSize = batchSize;
        this.weight = weight;
        this.ownerId = ownerId;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getWeight() {
        return weight;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public StandalonePriceRuleStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceRuleStatus status) {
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

    public boolean canMoveTo(StandalonePriceRuleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == StandalonePriceRuleStatus.CLOSED;
            }
            case PENDING -> {
                return next == StandalonePriceRuleStatus.ACTIVE || next == StandalonePriceRuleStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == StandalonePriceRuleStatus.SUSPENDED;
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

    public void moveTo(StandalonePriceRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "standalone price rule", code);
    }

    public double effectiveVolume() {
        return Math.round((weight - (double) batchSize) * 100.0) / 100.0;
    }

    public StandalonePriceRule copy() {
        return new StandalonePriceRule(code, title, endsAt, batchSize, weight, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
