package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.text.Text;

/** A seasonal collateral score. Its code is unique within a tenant. */
public final class SeasonalCollateralScore {
    private final String code;
    private final String name;
    private final int windowDays;
    private String entityCode;
    private final int quantity;
    private String ledgerCode;
    private final double minimum;
    private final String label;
    private int retries;
    private int revision;
    private SeasonalCollateralScoreStatus status;

    public SeasonalCollateralScore(
            String code,
            String name,
            int windowDays,
            String entityCode,
            int quantity,
            String ledgerCode,
            double minimum,
            String label,
            int retries,
            int revision,
            SeasonalCollateralScoreStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.entityCode = entityCode;
        this.quantity = quantity;
        this.ledgerCode = ledgerCode;
        this.minimum = minimum;
        this.label = label;
        this.retries = retries;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public SeasonalCollateralScoreStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCollateralScoreStatus status) {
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

    public boolean canMoveTo(SeasonalCollateralScoreStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SeasonalCollateralScoreStatus.DRAINING;
            }
            case WARMING -> {
                return next == SeasonalCollateralScoreStatus.DRAINING || next == SeasonalCollateralScoreStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalCollateralScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal collateral score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal collateral score", code);
    }

    public double projectedVolume() {
        return Math.round((double) revision * (double) windowDays * 100.0) / 100.0;
    }

    public SeasonalCollateralScore copy() {
        return new SeasonalCollateralScore(
                code,
                name,
                windowDays,
                entityCode,
                quantity,
                ledgerCode,
                minimum,
                label,
                retries,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
