package com.acme.finance.investor.fund.ledger;

import com.acme.finance.kit.text.Text;

/** A fund ledger. Its code is unique within a tenant. */
public final class FundLedger {
    private final String code;
    private final String name;
    private final String region;
    private final int retries;
    private final String currency;
    private final String externalRef;
    private FundLedgerStatus status;

    public FundLedger(
            String code,
            String name,
            String region,
            int retries,
            String currency,
            String externalRef,
            FundLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.retries = retries;
        this.currency = currency;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public int getRetries() {
        return retries;
    }

    public String getCurrency() {
        return currency;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public FundLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(FundLedgerStatus status) {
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

    public boolean canMoveTo(FundLedgerStatus next) {
        switch (status) {
            case IDLE -> {
                return next == FundLedgerStatus.READY || next == FundLedgerStatus.DRAINING;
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
                return next == FundLedgerStatus.DRAINING;
            }
            case DRAINING -> {
                return next == FundLedgerStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FundLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fund ledger", code);
    }

    public double measuredValue() {
        return (double) retries;
    }

    public FundLedger copy() {
        return new FundLedger(code, name, region, retries, currency, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
