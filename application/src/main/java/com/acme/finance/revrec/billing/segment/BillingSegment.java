package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A billing segment as the billing team keeps it. */
public final class BillingSegment {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private String externalRef;
    private final Map<String, String> attributes;
    private final int sequence;
    private double exposure;
    private int graceDays;
    private final double weight;
    private final int quantity;
    private final double ratio;
    private BillingSegmentStatus status;

    public BillingSegment(
            String code,
            String name,
            int durationMinutes,
            String externalRef,
            Map<String, String> attributes,
            int sequence,
            double exposure,
            int graceDays,
            double weight,
            int quantity,
            double ratio,
            BillingSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.externalRef = externalRef;
        this.attributes = attributes;
        this.sequence = sequence;
        this.exposure = exposure;
        this.graceDays = graceDays;
        this.weight = weight;
        this.quantity = quantity;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getSequence() {
        return sequence;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getWeight() {
        return weight;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getRatio() {
        return ratio;
    }

    public BillingSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(BillingSegmentStatus status) {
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

    public boolean canMoveTo(BillingSegmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == BillingSegmentStatus.DONE;
            }
            case QUEUED -> {
                return next == BillingSegmentStatus.RUNNING;
            }
            case RUNNING -> {
                return next == BillingSegmentStatus.DONE;
            }
            case DONE -> {
                return next == BillingSegmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(BillingSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedExposure() {
        return Math.round((ratio - (double) quantity) * 100.0) / 100.0;
    }

    public BillingSegment copy() {
        return new BillingSegment(
                code,
                name,
                durationMinutes,
                externalRef,
                attributes,
                sequence,
                exposure,
                graceDays,
                weight,
                quantity,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
