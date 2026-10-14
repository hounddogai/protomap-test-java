package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A legacy statutory return score as the statutory return team keeps it. */
public final class LegacyStatutoryReturnScore {
    private final String code;
    private String label;
    private final int sequence;
    private final Map<String, String> attributes;
    private final double maximum;
    private String costCenter;
    private final String channel;
    private final String notes;
    private LegacyStatutoryReturnScoreStatus status;

    public LegacyStatutoryReturnScore(
            String code,
            String label,
            int sequence,
            Map<String, String> attributes,
            double maximum,
            String costCenter,
            String channel,
            String notes,
            LegacyStatutoryReturnScoreStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.attributes = attributes;
        this.maximum = maximum;
        this.costCenter = costCenter;
        this.channel = channel;
        this.notes = notes;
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

    public int getSequence() {
        return sequence;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getChannel() {
        return channel;
    }

    public String getNotes() {
        return notes;
    }

    public LegacyStatutoryReturnScoreStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyStatutoryReturnScoreStatus status) {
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

    public boolean canMoveTo(LegacyStatutoryReturnScoreStatus next) {
        switch (status) {
            case NEW -> {
                return next == LegacyStatutoryReturnScoreStatus.QUEUED;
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

    public void moveTo(LegacyStatutoryReturnScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy statutory return score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy statutory return score", code);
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

    public double effectiveValue() {
        return Math.round((double) sequence * maximum * 100.0) / 100.0;
    }

    public LegacyStatutoryReturnScore copy() {
        return new LegacyStatutoryReturnScore(
                code,
                label,
                sequence,
                attributes,
                maximum,
                costCenter,
                channel,
                notes,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
