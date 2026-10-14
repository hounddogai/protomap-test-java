package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A reconciliation override. Its code is unique within a tenant. */
public final class ReconciliationOverride {
    private final String code;
    private String label;
    private int revision;
    private final int priority;
    private final String currency;
    private final String source;
    private final String channel;
    private final List<String> tags;
    private final String ownerId;
    private final String locale;
    private ReconciliationOverrideStatus status;

    public ReconciliationOverride(
            String code,
            String label,
            int revision,
            int priority,
            String currency,
            String source,
            String channel,
            List<String> tags,
            String ownerId,
            String locale,
            ReconciliationOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.priority = priority;
        this.currency = currency;
        this.source = source;
        this.channel = channel;
        this.tags = tags;
        this.ownerId = ownerId;
        this.locale = locale;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getPriority() {
        return priority;
    }

    public String getCurrency() {
        return currency;
    }

    public String getSource() {
        return source;
    }

    public String getChannel() {
        return channel;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getLocale() {
        return locale;
    }

    public ReconciliationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationOverrideStatus status) {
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

    public boolean canMoveTo(ReconciliationOverrideStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ReconciliationOverrideStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "reconciliation override", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedExposure() {
        return Math.round(((double) revision + (double) priority) * 100.0) / 100.0;
    }

    public ReconciliationOverride copy() {
        return new ReconciliationOverride(
                code,
                label,
                revision,
                priority,
                currency,
                source,
                channel,
                tags,
                ownerId,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
