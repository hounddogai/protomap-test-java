package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One reconciliation policy, with what the planners need to act on it. */
public final class ReconciliationPolicy {
    private final String code;
    private final String name;
    private final double principal;
    private final double exposure;
    private final double score;
    private final String region;
    private final String contactEmail;
    private final List<String> tags;
    private final double amount;
    private final String reviewer;
    private final String entityCode;
    private ReconciliationPolicyStatus status;

    public ReconciliationPolicy(
            String code,
            String name,
            double principal,
            double exposure,
            double score,
            String region,
            String contactEmail,
            List<String> tags,
            double amount,
            String reviewer,
            String entityCode,
            ReconciliationPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.exposure = exposure;
        this.score = score;
        this.region = region;
        this.contactEmail = contactEmail;
        this.tags = tags;
        this.amount = amount;
        this.reviewer = reviewer;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getExposure() {
        return exposure;
    }

    public double getScore() {
        return score;
    }

    public String getRegion() {
        return region;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getAmount() {
        return amount;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public ReconciliationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationPolicyStatus status) {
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

    public boolean canMoveTo(ReconciliationPolicyStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ReconciliationPolicyStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "reconciliation policy", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round((amount - principal) * 100.0) / 100.0;
    }

    public ReconciliationPolicy copy() {
        return new ReconciliationPolicy(
                code,
                name,
                principal,
                exposure,
                score,
                region,
                contactEmail,
                tags,
                amount,
                reviewer,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
