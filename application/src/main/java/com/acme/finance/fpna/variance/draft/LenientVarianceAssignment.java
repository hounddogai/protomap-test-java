package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.text.Text;

/** A lenient variance assignment as the variance team keeps it. */
public final class LenientVarianceAssignment {
    private String code;
    private final String label;
    private final int valueDate;
    private String locale;
    private double threshold;
    private String contactEmail;
    private final String unit;
    private LenientVarianceAssignmentStatus status;

    public LenientVarianceAssignment(
            String code,
            String label,
            int valueDate,
            String locale,
            double threshold,
            String contactEmail,
            String unit,
            LenientVarianceAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.locale = locale;
        this.threshold = threshold;
        this.contactEmail = contactEmail;
        this.unit = unit;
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

    public int getValueDate() {
        return valueDate;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getUnit() {
        return unit;
    }

    public LenientVarianceAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(LenientVarianceAssignmentStatus status) {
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

    public boolean canMoveTo(LenientVarianceAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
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
                return next == LenientVarianceAssignmentStatus.DONE || next == LenientVarianceAssignmentStatus.FAILED;
            }
            case DONE -> {
                return next == LenientVarianceAssignmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LenientVarianceAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient variance assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(threshold * (double) valueDate * 100.0) / 100.0;
    }

    public LenientVarianceAssignment copy() {
        return new LenientVarianceAssignment(code, label, valueDate, locale, threshold, contactEmail, unit, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
