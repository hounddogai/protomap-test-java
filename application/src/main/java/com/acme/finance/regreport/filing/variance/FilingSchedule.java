package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** One filing schedule, with what the planners need to act on it. */
public final class FilingSchedule {
    private final String code;
    private final String title;
    private final Map<String, String> attributes;
    private final List<String> tags;
    private final String name;
    private final int valueDate;
    private FilingScheduleStatus status;

    public FilingSchedule(
            String code,
            String title,
            Map<String, String> attributes,
            List<String> tags,
            String name,
            int valueDate,
            FilingScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.tags = tags;
        this.name = name;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public FilingScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(FilingScheduleStatus status) {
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

    public boolean canMoveTo(FilingScheduleStatus next) {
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
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == FilingScheduleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FilingScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "filing schedule", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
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
        return (double) valueDate;
    }

    public FilingSchedule copy() {
        return new FilingSchedule(code, title, attributes, tags, name, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
