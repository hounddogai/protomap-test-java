package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.text.Text;

/** A lease score. Its code is unique within a tenant. */
public final class LeaseScore {
    private String code;
    private final String name;
    private int updatedAt;
    private String ledgerCode;
    private final int tenorDays;
    private String region;
    private LeaseScoreStatus status;

    public LeaseScore(
            String code,
            String name,
            int updatedAt,
            String ledgerCode,
            int tenorDays,
            String region,
            LeaseScoreStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.ledgerCode = ledgerCode;
        this.tenorDays = tenorDays;
        this.region = region;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public LeaseScoreStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseScoreStatus status) {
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

    public boolean canMoveTo(LeaseScoreStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LeaseScoreStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LeaseScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "lease score", code);
    }

    public double adjustedTotal() {
        return Math.round(((double) tenorDays - (double) updatedAt) * 100.0) / 100.0;
    }

    public LeaseScore copy() {
        return new LeaseScore(code, name, updatedAt, ledgerCode, tenorDays, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
