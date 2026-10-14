package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.text.Text;

/** A adaptive fund audit. Its code is unique within a tenant. */
public final class AdaptiveFundAudit {
    private String code;
    private String name;
    private int version;
    private final int attempts;
    private String currency;
    private int endsAt;
    private final int durationMinutes;
    private AdaptiveFundAuditStatus status;

    public AdaptiveFundAudit(
            String code,
            String name,
            int version,
            int attempts,
            String currency,
            int endsAt,
            int durationMinutes,
            AdaptiveFundAuditStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.attempts = attempts;
        this.currency = currency;
        this.endsAt = endsAt;
        this.durationMinutes = durationMinutes;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public AdaptiveFundAuditStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveFundAuditStatus status) {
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

    public boolean canMoveTo(AdaptiveFundAuditStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == AdaptiveFundAuditStatus.DRAINING;
            }
            case DRAINING -> {
                return next == AdaptiveFundAuditStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveFundAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive fund audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) attempts - (double) durationMinutes) * 100.0) / 100.0;
    }

    public AdaptiveFundAudit copy() {
        return new AdaptiveFundAudit(code, name, version, attempts, currency, endsAt, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
