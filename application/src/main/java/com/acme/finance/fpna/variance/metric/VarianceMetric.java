package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.text.Text;

/** One variance metric, with what the planners need to act on it. */
public final class VarianceMetric {
    private final String code;
    private String label;
    private String glAccount;
    private final double principal;
    private double minimum;
    private final double score;
    private final double threshold;
    private final int windowDays;
    private String entityCode;
    private final int bookingDate;
    private VarianceMetricStatus status;

    public VarianceMetric(
            String code,
            String label,
            String glAccount,
            double principal,
            double minimum,
            double score,
            double threshold,
            int windowDays,
            String entityCode,
            int bookingDate,
            VarianceMetricStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.principal = principal;
        this.minimum = minimum;
        this.score = score;
        this.threshold = threshold;
        this.windowDays = windowDays;
        this.entityCode = entityCode;
        this.bookingDate = bookingDate;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getScore() {
        return score;
    }

    public double getThreshold() {
        return threshold;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public VarianceMetricStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceMetricStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == VarianceMetricStatus.ACTIVE || next == VarianceMetricStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == VarianceMetricStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(VarianceMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netExposure() {
        return Math.round((score - minimum) * 100.0) / 100.0;
    }

    public VarianceMetric copy() {
        return new VarianceMetric(
                code,
                label,
                glAccount,
                principal,
                minimum,
                score,
                threshold,
                windowDays,
                entityCode,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
