package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One reconciliation draft, with what the planners need to act on it. */
public final class ReconciliationDraft {
    private final String code;
    private String label;
    private final boolean active;
    private final Map<String, String> attributes;
    private final int batchSize;
    private ReconciliationDraftStatus status;

    public ReconciliationDraft(
            String code,
            String label,
            boolean active,
            Map<String, String> attributes,
            int batchSize,
            ReconciliationDraftStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.attributes = attributes;
        this.batchSize = batchSize;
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

    public boolean isActive() {
        return active;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public ReconciliationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationDraftStatus status) {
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

    public boolean canMoveTo(ReconciliationDraftStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ReconciliationDraftStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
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

    public void moveTo(ReconciliationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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
        return (double) batchSize;
    }

    public ReconciliationDraft copy() {
        return new ReconciliationDraft(code, label, active, attributes, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
