package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.text.Text;

/** A forecast slot. Its code is unique within a tenant. */
public final class ForecastSlot {
    private String code;
    private String label;
    private String fiscalPeriod;
    private final double threshold;
    private String checksum;
    private ForecastSlotStatus status;

    public ForecastSlot(
            String code,
            String label,
            String fiscalPeriod,
            double threshold,
            String checksum,
            ForecastSlotStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.threshold = threshold;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public ForecastSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastSlotStatus status) {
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

    public boolean canMoveTo(ForecastSlotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ForecastSlotStatus.PUBLISHED || next == ForecastSlotStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ForecastSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return threshold;
    }

    public ForecastSlot copy() {
        return new ForecastSlot(code, label, fiscalPeriod, threshold, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
