package com.acme.finance.regreport.submission.submissionbudget;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A submission threshold. Its code is unique within a tenant. */
public final class SubmissionThreshold {
    private final String code;
    private String label;
    private final Map<String, String> attributes;
    private double budget;
    private final int sequence;
    private int endsAt;
    private String phone;
    private SubmissionThresholdStatus status;

    public SubmissionThreshold(
            String code,
            String label,
            Map<String, String> attributes,
            double budget,
            int sequence,
            int endsAt,
            String phone,
            SubmissionThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.budget = budget;
        this.sequence = sequence;
        this.endsAt = endsAt;
        this.phone = phone;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getSequence() {
        return sequence;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public SubmissionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SubmissionThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == SubmissionThresholdStatus.REVOKED;
            }
            case GRANTED -> {
                return next == SubmissionThresholdStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == SubmissionThresholdStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double projectedVolume() {
        return Math.round((double) endsAt * budget * 100.0) / 100.0;
    }

    public SubmissionThreshold copy() {
        return new SubmissionThreshold(code, label, attributes, budget, sequence, endsAt, phone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
