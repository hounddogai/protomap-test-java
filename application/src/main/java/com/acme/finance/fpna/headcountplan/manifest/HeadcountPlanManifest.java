package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One headcount plan manifest, with what the planners need to act on it. */
public final class HeadcountPlanManifest {
    private final String code;
    private final String label;
    private final double minimum;
    private final String unit;
    private final Map<String, String> attributes;
    private final String title;
    private HeadcountPlanManifestStatus status;

    public HeadcountPlanManifest(
            String code,
            String label,
            double minimum,
            String unit,
            Map<String, String> attributes,
            String title,
            HeadcountPlanManifestStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.unit = unit;
        this.attributes = attributes;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getUnit() {
        return unit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getTitle() {
        return title;
    }

    public HeadcountPlanManifestStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanManifestStatus status) {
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

    public boolean canMoveTo(HeadcountPlanManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == HeadcountPlanManifestStatus.SUSPENDED;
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "headcount plan manifest", code);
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
        return minimum;
    }

    public HeadcountPlanManifest copy() {
        return new HeadcountPlanManifest(code, label, minimum, unit, attributes, title, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
