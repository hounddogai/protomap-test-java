package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One filing mapping, with what the planners need to act on it. */
public final class FilingMapping {
    private final String code;
    private final String label;
    private String notes;
    private final double maximum;
    private String channel;
    private final List<String> tags;
    private int quantity;
    private final double floorValue;
    private FilingMappingStatus status;

    public FilingMapping(
            String code,
            String label,
            String notes,
            double maximum,
            String channel,
            List<String> tags,
            int quantity,
            double floorValue,
            FilingMappingStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.maximum = maximum;
        this.channel = channel;
        this.tags = tags;
        this.quantity = quantity;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public FilingMappingStatus getStatus() {
        return status;
    }

    public void setStatus(FilingMappingStatus status) {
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

    public boolean canMoveTo(FilingMappingStatus next) {
        switch (status) {
            case NEW -> {
                return next == FilingMappingStatus.QUEUED || next == FilingMappingStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == FilingMappingStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FilingMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double netValue() {
        return Math.round(((double) quantity + maximum) * 100.0) / 100.0;
    }

    public FilingMapping copy() {
        return new FilingMapping(code, label, notes, maximum, channel, tags, quantity, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
