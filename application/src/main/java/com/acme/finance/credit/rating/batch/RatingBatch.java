package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.text.Text;

/** A rating batch. Its code is unique within a tenant. */
public final class RatingBatch {
    private final String code;
    private String label;
    private String country;
    private final double minimum;
    private final double principal;
    private final String entityCode;
    private final double interestRate;
    private final String costCenter;
    private final double exposure;
    private final int tenorDays;
    private final String notes;
    private RatingBatchStatus status;

    public RatingBatch(
            String code,
            String label,
            String country,
            double minimum,
            double principal,
            String entityCode,
            double interestRate,
            String costCenter,
            double exposure,
            int tenorDays,
            String notes,
            RatingBatchStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.minimum = minimum;
        this.principal = principal;
        this.entityCode = entityCode;
        this.interestRate = interestRate;
        this.costCenter = costCenter;
        this.exposure = exposure;
        this.tenorDays = tenorDays;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getExposure() {
        return exposure;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getNotes() {
        return notes;
    }

    public RatingBatchStatus getStatus() {
        return status;
    }

    public void setStatus(RatingBatchStatus status) {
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

    public boolean canMoveTo(RatingBatchStatus next) {
        switch (status) {
            case NEW -> {
                return next == RatingBatchStatus.FAILED;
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
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round((principal - minimum) * 100.0) / 100.0;
    }

    public RatingBatch copy() {
        return new RatingBatch(
                code,
                label,
                country,
                minimum,
                principal,
                entityCode,
                interestRate,
                costCenter,
                exposure,
                tenorDays,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
