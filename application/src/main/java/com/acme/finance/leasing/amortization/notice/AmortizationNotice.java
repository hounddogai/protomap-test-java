package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A amortization notice. Its code is unique within a tenant. */
public final class AmortizationNotice {
    private final String code;
    private final String label;
    private final int sequence;
    private final double weight;
    private final String segment;
    private double approvalLimit;
    private String phone;
    private final boolean archived;
    private final Map<String, String> attributes;
    private final int attempts;
    private int version;
    private AmortizationNoticeStatus status;

    public AmortizationNotice(
            String code,
            String label,
            int sequence,
            double weight,
            String segment,
            double approvalLimit,
            String phone,
            boolean archived,
            Map<String, String> attributes,
            int attempts,
            int version,
            AmortizationNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.weight = weight;
        this.segment = segment;
        this.approvalLimit = approvalLimit;
        this.phone = phone;
        this.archived = archived;
        this.attributes = attributes;
        this.attempts = attempts;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getSequence() {
        return sequence;
    }

    public double getWeight() {
        return weight;
    }

    public String getSegment() {
        return segment;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isArchived() {
        return archived;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public AmortizationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationNoticeStatus status) {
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

    public boolean canMoveTo(AmortizationNoticeStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == AmortizationNoticeStatus.DONE || next == AmortizationNoticeStatus.FAILED;
            }
            case DONE -> {
                return next == AmortizationNoticeStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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
        return Math.round((approvalLimit + (double) version) * 100.0) / 100.0;
    }

    public AmortizationNotice copy() {
        return new AmortizationNotice(
                code,
                label,
                sequence,
                weight,
                segment,
                approvalLimit,
                phone,
                archived,
                attributes,
                attempts,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
