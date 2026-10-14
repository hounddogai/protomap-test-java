package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.kit.text.Text;

/** One tax lot checkpoint, with what the planners need to act on it. */
public final class TaxLotCheckpoint {
    private final String code;
    private final String title;
    private final double taxRate;
    private final String label;
    private int version;
    private final double discount;
    private TaxLotCheckpointStatus status;

    public TaxLotCheckpoint(
            String code,
            String title,
            double taxRate,
            String label,
            int version,
            double discount,
            TaxLotCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.label = label;
        this.version = version;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getDiscount() {
        return discount;
    }

    public TaxLotCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == TaxLotCheckpointStatus.REOPENED || next == TaxLotCheckpointStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == TaxLotCheckpointStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveExposure() {
        return Math.round((double) version * discount * 100.0) / 100.0;
    }

    public TaxLotCheckpoint copy() {
        return new TaxLotCheckpoint(code, title, taxRate, label, version, discount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
