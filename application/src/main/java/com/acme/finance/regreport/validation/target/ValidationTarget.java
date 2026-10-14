package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One validation target, with what the planners need to act on it. */
public final class ValidationTarget {
    private final String code;
    private String label;
    private int version;
    private final String channel;
    private double floorValue;
    private final String locale;
    private final List<String> tags;
    private final double minimum;
    private ValidationTargetStatus status;

    public ValidationTarget(
            String code,
            String label,
            int version,
            String channel,
            double floorValue,
            String locale,
            List<String> tags,
            double minimum,
            ValidationTargetStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.channel = channel;
        this.floorValue = floorValue;
        this.locale = locale;
        this.tags = tags;
        this.minimum = minimum;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChannel() {
        return channel;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getLocale() {
        return locale;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getMinimum() {
        return minimum;
    }

    public ValidationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationTargetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ValidationTargetStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedValue() {
        return Math.round((minimum - (double) version) * 100.0) / 100.0;
    }

    public ValidationTarget copy() {
        return new ValidationTarget(code, label, version, channel, floorValue, locale, tags, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
