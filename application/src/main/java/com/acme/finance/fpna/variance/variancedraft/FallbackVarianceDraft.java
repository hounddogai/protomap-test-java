package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A fallback variance draft as the variance team keeps it. */
public final class FallbackVarianceDraft {
    private final String code;
    private final String title;
    private final String unit;
    private final Map<String, String> attributes;
    private final int sequence;
    private final String counterparty;
    private FallbackVarianceDraftStatus status;

    public FallbackVarianceDraft(
            String code,
            String title,
            String unit,
            Map<String, String> attributes,
            int sequence,
            String counterparty,
            FallbackVarianceDraftStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.attributes = attributes;
        this.sequence = sequence;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public FallbackVarianceDraftStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackVarianceDraftStatus status) {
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

    public boolean canMoveTo(FallbackVarianceDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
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
                return next == FallbackVarianceDraftStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackVarianceDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback variance draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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

    public double measuredValue() {
        return (double) sequence;
    }

    public FallbackVarianceDraft copy() {
        return new FallbackVarianceDraft(code, title, unit, attributes, sequence, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
