package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A capped scenario summary. Its code is unique within a tenant. */
public final class CappedScenarioSummary {
    private final String code;
    private final String name;
    private final int retries;
    private final boolean approved;
    private final String channel;
    private final String locale;
    private final String notes;
    private final Map<String, String> attributes;
    private int updatedAt;
    private final String contactEmail;
    private CappedScenarioSummaryStatus status;

    public CappedScenarioSummary(
            String code,
            String name,
            int retries,
            boolean approved,
            String channel,
            String locale,
            String notes,
            Map<String, String> attributes,
            int updatedAt,
            String contactEmail,
            CappedScenarioSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.approved = approved;
        this.channel = channel;
        this.locale = locale;
        this.notes = notes;
        this.attributes = attributes;
        this.updatedAt = updatedAt;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getChannel() {
        return channel;
    }

    public String getLocale() {
        return locale;
    }

    public String getNotes() {
        return notes;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public CappedScenarioSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(CappedScenarioSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedScenarioSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedScenarioSummaryStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == CappedScenarioSummaryStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CappedScenarioSummaryStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedScenarioSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped scenario summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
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

    public double netExposure() {
        return Math.round(((double) retries - (double) updatedAt) * 100.0) / 100.0;
    }

    public CappedScenarioSummary copy() {
        return new CappedScenarioSummary(
                code,
                name,
                retries,
                approved,
                channel,
                locale,
                notes,
                attributes,
                updatedAt,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
