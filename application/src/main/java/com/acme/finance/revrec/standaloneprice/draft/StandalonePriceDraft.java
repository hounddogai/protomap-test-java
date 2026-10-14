package com.acme.finance.revrec.standaloneprice.draft;

import com.acme.finance.kit.text.Text;

/** The record of a standalone price draft and its current status. */
public final class StandalonePriceDraft {
    private final String code;
    private final String title;
    private String ledgerCode;
    private final int batchSize;
    private String country;
    private StandalonePriceDraftStatus status;

    public StandalonePriceDraft(
            String code,
            String title,
            String ledgerCode,
            int batchSize,
            String country,
            StandalonePriceDraftStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.batchSize = batchSize;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public StandalonePriceDraftStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceDraftStatus status) {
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

    public boolean canMoveTo(StandalonePriceDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StandalonePriceDraftStatus.GRANTED || next == StandalonePriceDraftStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == StandalonePriceDraftStatus.REVOKED;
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

    public void moveTo(StandalonePriceDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public StandalonePriceDraft copy() {
        return new StandalonePriceDraft(code, title, ledgerCode, batchSize, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
