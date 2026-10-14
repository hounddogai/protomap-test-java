package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A allocation bundle as the allocation team keeps it. */
public final class AllocationBundle {
    private String code;
    private String label;
    private final double fxRate;
    private int sequence;
    private final Map<String, String> attributes;
    private int endsAt;
    private AllocationBundleStatus status;

    public AllocationBundle(
            String code,
            String label,
            double fxRate,
            int sequence,
            Map<String, String> attributes,
            int endsAt,
            AllocationBundleStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.sequence = sequence;
        this.attributes = attributes;
        this.endsAt = endsAt;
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

    public double getFxRate() {
        return fxRate;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public AllocationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AllocationBundleStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == AllocationBundleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AllocationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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

    public double projectedTotal() {
        return Math.round(((double) endsAt + (double) sequence) * 100.0) / 100.0;
    }

    public AllocationBundle copy() {
        return new AllocationBundle(code, label, fxRate, sequence, attributes, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
