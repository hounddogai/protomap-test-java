package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.kit.text.Text;

/** The record of a amortization override and its current status. */
public final class AmortizationOverride {
    private String code;
    private final String label;
    private final String source;
    private int endsAt;
    private String segment;
    private final String summary;
    private final double amount;
    private double exposure;
    private AmortizationOverrideStatus status;

    public AmortizationOverride(
            String code,
            String label,
            String source,
            int endsAt,
            String segment,
            String summary,
            double amount,
            double exposure,
            AmortizationOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.endsAt = endsAt;
        this.segment = segment;
        this.summary = summary;
        this.amount = amount;
        this.exposure = exposure;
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

    public String getSource() {
        return source;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getSummary() {
        return summary;
    }

    public double getAmount() {
        return amount;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public AmortizationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationOverrideStatus status) {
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

    public boolean canMoveTo(AmortizationOverrideStatus next) {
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == AmortizationOverrideStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netExposure() {
        return Math.round((exposure - amount) * 100.0) / 100.0;
    }

    public AmortizationOverride copy() {
        return new AmortizationOverride(code, label, source, endsAt, segment, summary, amount, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
