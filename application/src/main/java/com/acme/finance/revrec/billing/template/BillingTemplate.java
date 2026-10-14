package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One billing template, with what the planners need to act on it. */
public final class BillingTemplate {
    private final String code;
    private final String name;
    private final Map<String, String> attributes;
    private final String notes;
    private final int attempts;
    private BillingTemplateStatus status;

    public BillingTemplate(
            String code,
            String name,
            Map<String, String> attributes,
            String notes,
            int attempts,
            BillingTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.notes = notes;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getNotes() {
        return notes;
    }

    public int getAttempts() {
        return attempts;
    }

    public BillingTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(BillingTemplateStatus status) {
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

    public boolean canMoveTo(BillingTemplateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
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
                return next == BillingTemplateStatus.FAILED;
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

    public void moveTo(BillingTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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
        return (double) attempts;
    }

    public BillingTemplate copy() {
        return new BillingTemplate(code, name, attributes, notes, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
