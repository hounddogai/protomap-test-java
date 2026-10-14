package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.text.Text;

/** A consolidation score. Its code is unique within a tenant. */
public final class ConsolidationScore {
    private final String code;
    private final String name;
    private final double budget;
    private int endsAt;
    private String checksum;
    private final String fiscalPeriod;
    private final int batchSize;
    private final String timezone;
    private final boolean active;
    private int createdAt;
    private ConsolidationScoreStatus status;

    public ConsolidationScore(
            String code,
            String name,
            double budget,
            int endsAt,
            String checksum,
            String fiscalPeriod,
            int batchSize,
            String timezone,
            boolean active,
            int createdAt,
            ConsolidationScoreStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.endsAt = endsAt;
        this.checksum = checksum;
        this.fiscalPeriod = fiscalPeriod;
        this.batchSize = batchSize;
        this.timezone = timezone;
        this.active = active;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isActive() {
        return active;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public ConsolidationScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationScoreStatus status) {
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

    public boolean canMoveTo(ConsolidationScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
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
                return next == ConsolidationScoreStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "consolidation score", code);
    }

    public double netValue() {
        return Math.round(((double) createdAt + (double) batchSize) * 100.0) / 100.0;
    }

    public ConsolidationScore copy() {
        return new ConsolidationScore(
                code,
                name,
                budget,
                endsAt,
                checksum,
                fiscalPeriod,
                batchSize,
                timezone,
                active,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
