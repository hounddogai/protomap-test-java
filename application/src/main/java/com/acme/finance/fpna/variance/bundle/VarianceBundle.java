package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a variance bundle and its current status. */
public final class VarianceBundle {
    private String code;
    private String name;
    private String fiscalPeriod;
    private final int windowDays;
    private String category;
    private VarianceBundleStatus status;

    public VarianceBundle(
            String code,
            String name,
            String fiscalPeriod,
            int windowDays,
            String category,
            VarianceBundleStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.windowDays = windowDays;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public VarianceBundleStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceBundleStatus status) {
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

    public boolean canMoveTo(VarianceBundleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == VarianceBundleStatus.REVOKED || next == VarianceBundleStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(VarianceBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) windowDays;
    }

    public VarianceBundle copy() {
        return new VarianceBundle(code, name, fiscalPeriod, windowDays, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
