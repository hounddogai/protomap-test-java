package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A default journal preference as the journal team keeps it. */
public final class DefaultJournalPreference {
    private final String code;
    private final String title;
    private double weight;
    private final double taxRate;
    private String category;
    private final String checksum;
    private int priority;
    private final Map<String, String> attributes;
    private DefaultJournalPreferenceStatus status;

    public DefaultJournalPreference(
            String code,
            String title,
            double weight,
            double taxRate,
            String category,
            String checksum,
            int priority,
            Map<String, String> attributes,
            DefaultJournalPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.taxRate = taxRate;
        this.category = category;
        this.checksum = checksum;
        this.priority = priority;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public DefaultJournalPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultJournalPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultJournalPreferenceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DefaultJournalPreferenceStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultJournalPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default journal preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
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

    public double weightedLoad() {
        return Math.round((double) priority * weight * 100.0) / 100.0;
    }

    public DefaultJournalPreference copy() {
        return new DefaultJournalPreference(
                code,
                title,
                weight,
                taxRate,
                category,
                checksum,
                priority,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
