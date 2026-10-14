package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.text.Text;

/** A tax lot rollup as the tax lot team keeps it. */
public final class TaxLotRollup {
    private String code;
    private String label;
    private final String title;
    private String name;
    private double taxRate;
    private TaxLotRollupStatus status;

    public TaxLotRollup(
            String code,
            String label,
            String title,
            String name,
            double taxRate,
            TaxLotRollupStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.name = name;
        this.taxRate = taxRate;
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

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public TaxLotRollupStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotRollupStatus status) {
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

    public boolean canMoveTo(TaxLotRollupStatus next) {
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
                return next == TaxLotRollupStatus.REVOKED;
            }
            case REVOKED -> {
                return next == TaxLotRollupStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return taxRate;
    }

    public TaxLotRollup copy() {
        return new TaxLotRollup(code, label, title, name, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
