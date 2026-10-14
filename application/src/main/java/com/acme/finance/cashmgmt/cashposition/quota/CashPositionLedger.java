package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.text.Text;

/** A cash position ledger. Its code is unique within a tenant. */
public final class CashPositionLedger {
    private String code;
    private final String title;
    private int version;
    private String country;
    private String region;
    private CashPositionLedgerStatus status;

    public CashPositionLedger(
            String code,
            String title,
            int version,
            String country,
            String region,
            CashPositionLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.country = country;
        this.region = region;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public CashPositionLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionLedgerStatus status) {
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

    public boolean canMoveTo(CashPositionLedgerStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CashPositionLedgerStatus.ACTIVE || next == CashPositionLedgerStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CashPositionLedgerStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) version;
    }

    public CashPositionLedger copy() {
        return new CashPositionLedger(code, title, version, country, region, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
