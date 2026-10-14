package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.text.Text;

/** A rolling sweep forecast as the sweep team keeps it. */
public final class RollingSweepForecast {
    private final String code;
    private String name;
    private String ledgerCode;
    private String reviewer;
    private final boolean archived;
    private final double rate;
    private int endsAt;
    private final String locale;
    private final String counterparty;
    private final boolean approved;
    private final int expiresAt;
    private RollingSweepForecastStatus status;

    public RollingSweepForecast(
            String code,
            String name,
            String ledgerCode,
            String reviewer,
            boolean archived,
            double rate,
            int endsAt,
            String locale,
            String counterparty,
            boolean approved,
            int expiresAt,
            RollingSweepForecastStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.reviewer = reviewer;
        this.archived = archived;
        this.rate = rate;
        this.endsAt = endsAt;
        this.locale = locale;
        this.counterparty = counterparty;
        this.approved = approved;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getRate() {
        return rate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLocale() {
        return locale;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public RollingSweepForecastStatus getStatus() {
        return status;
    }

    public void setStatus(RollingSweepForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingSweepForecastStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RollingSweepForecastStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingSweepForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling sweep forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rolling sweep forecast", code);
    }

    public double effectiveExposure() {
        return Math.round((rate + (double) expiresAt) * 100.0) / 100.0;
    }

    public RollingSweepForecast copy() {
        return new RollingSweepForecast(
                code,
                name,
                ledgerCode,
                reviewer,
                archived,
                rate,
                endsAt,
                locale,
                counterparty,
                approved,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
