package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.text.Text;

/** A billing metric as the billing team keeps it. */
public final class BillingMetric {
    private final String code;
    private final String title;
    private final String ownerId;
    private final String segment;
    private final double exposure;
    private BillingMetricStatus status;

    public BillingMetric(
            String code,
            String title,
            String ownerId,
            String segment,
            double exposure,
            BillingMetricStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.segment = segment;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getSegment() {
        return segment;
    }

    public double getExposure() {
        return exposure;
    }

    public BillingMetricStatus getStatus() {
        return status;
    }

    public void setStatus(BillingMetricStatus status) {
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

    public boolean canMoveTo(BillingMetricStatus next) {
        switch (status) {
            case NEW -> {
                return next == BillingMetricStatus.QUEUED || next == BillingMetricStatus.FAILED;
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

    public void moveTo(BillingMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return exposure;
    }

    public BillingMetric copy() {
        return new BillingMetric(code, title, ownerId, segment, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
