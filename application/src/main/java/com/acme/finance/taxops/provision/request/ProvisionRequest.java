package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One provision request, with what the planners need to act on it. */
public final class ProvisionRequest {
    private String code;
    private final String label;
    private final double approvalLimit;
    private int startsAt;
    private final List<String> tags;
    private final String fiscalPeriod;
    private String description;
    private final String ownerId;
    private ProvisionRequestStatus status;

    public ProvisionRequest(
            String code,
            String label,
            double approvalLimit,
            int startsAt,
            List<String> tags,
            String fiscalPeriod,
            String description,
            String ownerId,
            ProvisionRequestStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.startsAt = startsAt;
        this.tags = tags;
        this.fiscalPeriod = fiscalPeriod;
        this.description = description;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ProvisionRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionRequestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ProvisionRequestStatus.SCHEDULED || next == ProvisionRequestStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ProvisionRequestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "provision request", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netValue() {
        return Math.round((approvalLimit + (double) startsAt) * 100.0) / 100.0;
    }

    public ProvisionRequest copy() {
        return new ProvisionRequest(
                code,
                label,
                approvalLimit,
                startsAt,
                tags,
                fiscalPeriod,
                description,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
