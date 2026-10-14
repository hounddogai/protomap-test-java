package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a credit line milestone and its current status. */
public final class CreditLineMilestone {
    private String code;
    private String name;
    private final double approvalLimit;
    private final List<String> tags;
    private String country;
    private int version;
    private CreditLineMilestoneStatus status;

    public CreditLineMilestone(
            String code,
            String name,
            double approvalLimit,
            List<String> tags,
            String country,
            int version,
            CreditLineMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.tags = tags;
        this.country = country;
        this.version = version;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public CreditLineMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineMilestoneStatus status) {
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

    public boolean canMoveTo(CreditLineMilestoneStatus next) {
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
                return next == CreditLineMilestoneStatus.RUNNING;
            }
            case RUNNING -> {
                return next == CreditLineMilestoneStatus.DONE;
            }
            case DONE -> {
                return next == CreditLineMilestoneStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round(((double) version - approvalLimit) * 100.0) / 100.0;
    }

    public CreditLineMilestone copy() {
        return new CreditLineMilestone(code, name, approvalLimit, tags, country, version, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
