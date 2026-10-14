package com.acme.finance.regreport.attestation.window;

import com.acme.finance.kit.text.Text;

/** A attestation policy. Its code is unique within a tenant. */
public final class AttestationPolicy {
    private String code;
    private final String name;
    private String costCenter;
    private final double score;
    private String summary;
    private final String source;
    private final double principal;
    private final int valueDate;
    private final String segment;
    private final String channel;
    private final String description;
    private AttestationPolicyStatus status;

    public AttestationPolicy(
            String code,
            String name,
            String costCenter,
            double score,
            String summary,
            String source,
            double principal,
            int valueDate,
            String segment,
            String channel,
            String description,
            AttestationPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.score = score;
        this.summary = summary;
        this.source = source;
        this.principal = principal;
        this.valueDate = valueDate;
        this.segment = segment;
        this.channel = channel;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getScore() {
        return score;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getSource() {
        return source;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getSegment() {
        return segment;
    }

    public String getChannel() {
        return channel;
    }

    public String getDescription() {
        return description;
    }

    public AttestationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationPolicyStatus status) {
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

    public boolean canMoveTo(AttestationPolicyStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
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
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == AttestationPolicyStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AttestationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) valueDate - principal) * 100.0) / 100.0;
    }

    public AttestationPolicy copy() {
        return new AttestationPolicy(
                code,
                name,
                costCenter,
                score,
                summary,
                source,
                principal,
                valueDate,
                segment,
                channel,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
