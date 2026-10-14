package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.text.Text;

/** One tax lot bundle, with what the planners need to act on it. */
public final class TaxLotBundle {
    private String code;
    private final String title;
    private final boolean archived;
    private int createdAt;
    private final int attempts;
    private final boolean visible;
    private String fiscalPeriod;
    private final int batchSize;
    private final String ledgerCode;
    private TaxLotBundleStatus status;

    public TaxLotBundle(
            String code,
            String title,
            boolean archived,
            int createdAt,
            int attempts,
            boolean visible,
            String fiscalPeriod,
            int batchSize,
            String ledgerCode,
            TaxLotBundleStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.createdAt = createdAt;
        this.attempts = attempts;
        this.visible = visible;
        this.fiscalPeriod = fiscalPeriod;
        this.batchSize = batchSize;
        this.ledgerCode = ledgerCode;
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

    public boolean isArchived() {
        return archived;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public TaxLotBundleStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TaxLotBundleStatus.APPROVED || next == TaxLotBundleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == TaxLotBundleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TaxLotBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round(((double) batchSize - (double) attempts) * 100.0) / 100.0;
    }

    public TaxLotBundle copy() {
        return new TaxLotBundle(
                code,
                title,
                archived,
                createdAt,
                attempts,
                visible,
                fiscalPeriod,
                batchSize,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
