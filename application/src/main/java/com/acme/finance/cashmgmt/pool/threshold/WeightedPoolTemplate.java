package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.text.Text;

/** One weighted pool template, with what the planners need to act on it. */
public final class WeightedPoolTemplate {
    private final String code;
    private final String label;
    private final double taxRate;
    private final String locale;
    private final String entityCode;
    private final String fiscalPeriod;
    private final String reviewer;
    private final double fxRate;
    private final int batchSize;
    private WeightedPoolTemplateStatus status;

    public WeightedPoolTemplate(
            String code,
            String label,
            double taxRate,
            String locale,
            String entityCode,
            String fiscalPeriod,
            String reviewer,
            double fxRate,
            int batchSize,
            WeightedPoolTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.locale = locale;
        this.entityCode = entityCode;
        this.fiscalPeriod = fiscalPeriod;
        this.reviewer = reviewer;
        this.fxRate = fxRate;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getLocale() {
        return locale;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public WeightedPoolTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPoolTemplateStatus status) {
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

    public boolean canMoveTo(WeightedPoolTemplateStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedPoolTemplateStatus.QUEUED || next == WeightedPoolTemplateStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == WeightedPoolTemplateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WeightedPoolTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted pool template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netLoad() {
        return Math.round((double) batchSize * taxRate * 100.0) / 100.0;
    }

    public WeightedPoolTemplate copy() {
        return new WeightedPoolTemplate(
                code,
                label,
                taxRate,
                locale,
                entityCode,
                fiscalPeriod,
                reviewer,
                fxRate,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
