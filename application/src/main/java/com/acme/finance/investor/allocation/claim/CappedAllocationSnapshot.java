package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.text.Text;

/** A capped allocation snapshot. Its code is unique within a tenant. */
public final class CappedAllocationSnapshot {
    private String code;
    private String title;
    private final int limit;
    private int version;
    private final String fiscalPeriod;
    private String currency;
    private final int retries;
    private final double score;
    private final String counterparty;
    private final boolean archived;
    private CappedAllocationSnapshotStatus status;

    public CappedAllocationSnapshot(
            String code,
            String title,
            int limit,
            int version,
            String fiscalPeriod,
            String currency,
            int retries,
            double score,
            String counterparty,
            boolean archived,
            CappedAllocationSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.version = version;
        this.fiscalPeriod = fiscalPeriod;
        this.currency = currency;
        this.retries = retries;
        this.score = score;
        this.counterparty = counterparty;
        this.archived = archived;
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

    public int getLimit() {
        return limit;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getRetries() {
        return retries;
    }

    public double getScore() {
        return score;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isArchived() {
        return archived;
    }

    public CappedAllocationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAllocationSnapshotStatus status) {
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

    public boolean canMoveTo(CappedAllocationSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CappedAllocationSnapshotStatus.EXPIRED;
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

    public void moveTo(CappedAllocationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped allocation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveValue() {
        return Math.round((double) version * (double) retries * 100.0) / 100.0;
    }

    public CappedAllocationSnapshot copy() {
        return new CappedAllocationSnapshot(
                code,
                title,
                limit,
                version,
                fiscalPeriod,
                currency,
                retries,
                score,
                counterparty,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
