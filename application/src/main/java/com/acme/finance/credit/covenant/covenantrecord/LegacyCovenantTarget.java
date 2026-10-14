package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.text.Text;

/** One legacy covenant target, with what the planners need to act on it. */
public final class LegacyCovenantTarget {
    private String code;
    private final String title;
    private final String timezone;
    private final int retries;
    private int version;
    private String country;
    private final String counterparty;
    private LegacyCovenantTargetStatus status;

    public LegacyCovenantTarget(
            String code,
            String title,
            String timezone,
            int retries,
            int version,
            String country,
            String counterparty,
            LegacyCovenantTargetStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.retries = retries;
        this.version = version;
        this.country = country;
        this.counterparty = counterparty;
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

    public String getTimezone() {
        return timezone;
    }

    public int getRetries() {
        return retries;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public LegacyCovenantTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCovenantTargetStatus status) {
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

    public boolean canMoveTo(LegacyCovenantTargetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LegacyCovenantTargetStatus.READY;
            }
            case WARMING -> {
                return next == LegacyCovenantTargetStatus.STOPPED;
            }
            case READY -> {
                return next == LegacyCovenantTargetStatus.DRAINING || next == LegacyCovenantTargetStatus.STOPPED;
            }
            case DRAINING -> {
                return next == LegacyCovenantTargetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LegacyCovenantTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy covenant target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round((double) version * (double) retries * 100.0) / 100.0;
    }

    public LegacyCovenantTarget copy() {
        return new LegacyCovenantTarget(code, title, timezone, retries, version, country, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
