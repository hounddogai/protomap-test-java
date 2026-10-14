package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.text.Text;

/** The record of a pending nexus template and its current status. */
public final class PendingNexusTemplate {
    private final String code;
    private final String label;
    private final double ceiling;
    private final int priority;
    private final double margin;
    private final int sequence;
    private final double approvalLimit;
    private PendingNexusTemplateStatus status;

    public PendingNexusTemplate(
            String code,
            String label,
            double ceiling,
            int priority,
            double margin,
            int sequence,
            double approvalLimit,
            PendingNexusTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.priority = priority;
        this.margin = margin;
        this.sequence = sequence;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getPriority() {
        return priority;
    }

    public double getMargin() {
        return margin;
    }

    public int getSequence() {
        return sequence;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public PendingNexusTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PendingNexusTemplateStatus status) {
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

    public boolean canMoveTo(PendingNexusTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PendingNexusTemplateStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == PendingNexusTemplateStatus.PUBLISHED || next == PendingNexusTemplateStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PendingNexusTemplateStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingNexusTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending nexus template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netVolume() {
        return Math.round((margin - (double) priority) * 100.0) / 100.0;
    }

    public PendingNexusTemplate copy() {
        return new PendingNexusTemplate(code, label, ceiling, priority, margin, sequence, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
