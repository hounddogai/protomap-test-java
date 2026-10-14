package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.text.Text;

/** A nexus template. Its code is unique within a tenant. */
public final class NexusTemplate {
    private final String code;
    private String name;
    private int retries;
    private String externalRef;
    private final double score;
    private NexusTemplateStatus status;

    public NexusTemplate(
            String code,
            String name,
            int retries,
            String externalRef,
            double score,
            NexusTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.externalRef = externalRef;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getScore() {
        return score;
    }

    public NexusTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(NexusTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NexusTemplateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == NexusTemplateStatus.PENDING || next == NexusTemplateStatus.CLOSED;
            }
            case PENDING -> {
                return next == NexusTemplateStatus.ACTIVE || next == NexusTemplateStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == NexusTemplateStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NexusTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) retries - score) * 100.0) / 100.0;
    }

    public NexusTemplate copy() {
        return new NexusTemplate(code, name, retries, externalRef, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
