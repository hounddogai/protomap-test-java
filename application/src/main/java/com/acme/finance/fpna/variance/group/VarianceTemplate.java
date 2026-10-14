package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.text.Text;

/** The record of a variance template and its current status. */
public final class VarianceTemplate {
    private final String code;
    private String title;
    private int valueDate;
    private final double taxRate;
    private double fxRate;
    private VarianceTemplateStatus status;

    public VarianceTemplate(
            String code,
            String title,
            int valueDate,
            double taxRate,
            double fxRate,
            VarianceTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.taxRate = taxRate;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public VarianceTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceTemplateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == VarianceTemplateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(VarianceTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedValue() {
        return Math.round(taxRate * (double) valueDate * 100.0) / 100.0;
    }

    public VarianceTemplate copy() {
        return new VarianceTemplate(code, title, valueDate, taxRate, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
