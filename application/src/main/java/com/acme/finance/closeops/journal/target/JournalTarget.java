package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a journal target and its current status. */
public final class JournalTarget {
    private final String code;
    private final String name;
    private final int valueDate;
    private final int batchSize;
    private final String source;
    private final int tenorDays;
    private final double ratio;
    private int expiresAt;
    private final int windowDays;
    private final String contactEmail;
    private final Map<String, String> attributes;
    private JournalTargetStatus status;

    public JournalTarget(
            String code,
            String name,
            int valueDate,
            int batchSize,
            String source,
            int tenorDays,
            double ratio,
            int expiresAt,
            int windowDays,
            String contactEmail,
            Map<String, String> attributes,
            JournalTargetStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.batchSize = batchSize;
        this.source = source;
        this.tenorDays = tenorDays;
        this.ratio = ratio;
        this.expiresAt = expiresAt;
        this.windowDays = windowDays;
        this.contactEmail = contactEmail;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getSource() {
        return source;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getRatio() {
        return ratio;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public JournalTargetStatus getStatus() {
        return status;
    }

    public void setStatus(JournalTargetStatus status) {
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

    public boolean canMoveTo(JournalTargetStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == JournalTargetStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == JournalTargetStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == JournalTargetStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(JournalTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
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

    public double effectiveVolume() {
        return Math.round(((double) batchSize - ratio) * 100.0) / 100.0;
    }

    public JournalTarget copy() {
        return new JournalTarget(
                code,
                name,
                valueDate,
                batchSize,
                source,
                tenorDays,
                ratio,
                expiresAt,
                windowDays,
                contactEmail,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
