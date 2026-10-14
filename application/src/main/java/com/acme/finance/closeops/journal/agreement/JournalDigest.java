package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A journal digest. Its code is unique within a tenant. */
public final class JournalDigest {
    private final String code;
    private final String name;
    private final double cost;
    private final String segment;
    private final boolean active;
    private final String label;
    private final Map<String, String> attributes;
    private final String currency;
    private final String summary;
    private JournalDigestStatus status;

    public JournalDigest(
            String code,
            String name,
            double cost,
            String segment,
            boolean active,
            String label,
            Map<String, String> attributes,
            String currency,
            String summary,
            JournalDigestStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.segment = segment;
        this.active = active;
        this.label = label;
        this.attributes = attributes;
        this.currency = currency;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isActive() {
        return active;
    }

    public String getLabel() {
        return label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCurrency() {
        return currency;
    }

    public String getSummary() {
        return summary;
    }

    public JournalDigestStatus getStatus() {
        return status;
    }

    public void setStatus(JournalDigestStatus status) {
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

    public boolean canMoveTo(JournalDigestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == JournalDigestStatus.VALIDATED || next == JournalDigestStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(JournalDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "journal digest", code);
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
        return cost;
    }

    public JournalDigest copy() {
        return new JournalDigest(code, name, cost, segment, active, label, attributes, currency, summary, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
