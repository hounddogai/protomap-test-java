package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.text.Text;

/** A legacy tax return record as the tax return team keeps it. */
public final class LegacyTaxReturnRecord {
    private final String code;
    private String title;
    private int createdAt;
    private final String counterparty;
    private int attempts;
    private String region;
    private final String unit;
    private LegacyTaxReturnRecordStatus status;

    public LegacyTaxReturnRecord(
            String code,
            String title,
            int createdAt,
            String counterparty,
            int attempts,
            String region,
            String unit,
            LegacyTaxReturnRecordStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.counterparty = counterparty;
        this.attempts = attempts;
        this.region = region;
        this.unit = unit;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getUnit() {
        return unit;
    }

    public LegacyTaxReturnRecordStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyTaxReturnRecordStatus status) {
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

    public boolean canMoveTo(LegacyTaxReturnRecordStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyTaxReturnRecordStatus.REVOKED || next == LegacyTaxReturnRecordStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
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

    public void moveTo(LegacyTaxReturnRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy tax return record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) attempts - (double) createdAt) * 100.0) / 100.0;
    }

    public LegacyTaxReturnRecord copy() {
        return new LegacyTaxReturnRecord(code, title, createdAt, counterparty, attempts, region, unit, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
