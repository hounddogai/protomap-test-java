package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a scenario group and its current status. */
public final class ScenarioGroup {
    private final String code;
    private final String label;
    private final double threshold;
    private final Map<String, String> attributes;
    private final String ledgerCode;
    private final String contactEmail;
    private ScenarioGroupStatus status;

    public ScenarioGroup(
            String code,
            String label,
            double threshold,
            Map<String, String> attributes,
            String ledgerCode,
            String contactEmail,
            ScenarioGroupStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.attributes = attributes;
        this.ledgerCode = ledgerCode;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getThreshold() {
        return threshold;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public ScenarioGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioGroupStatus status) {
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

    public boolean canMoveTo(ScenarioGroupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ScenarioGroupStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == ScenarioGroupStatus.REOPENED || next == ScenarioGroupStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scenario group", code);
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
        return threshold;
    }

    public ScenarioGroup copy() {
        return new ScenarioGroup(code, label, threshold, attributes, ledgerCode, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
