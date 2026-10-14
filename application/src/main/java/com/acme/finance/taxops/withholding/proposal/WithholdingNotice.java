package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A withholding notice. Its code is unique within a tenant. */
public final class WithholdingNotice {
    private final String code;
    private final String title;
    private final String summary;
    private final int retries;
    private final String entityCode;
    private final String reviewer;
    private final List<String> tags;
    private WithholdingNoticeStatus status;

    public WithholdingNotice(
            String code,
            String title,
            String summary,
            int retries,
            String entityCode,
            String reviewer,
            List<String> tags,
            WithholdingNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.retries = retries;
        this.entityCode = entityCode;
        this.reviewer = reviewer;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public int getRetries() {
        return retries;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getReviewer() {
        return reviewer;
    }

    public List<String> getTags() {
        return tags;
    }

    public WithholdingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingNoticeStatus status) {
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

    public boolean canMoveTo(WithholdingNoticeStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == WithholdingNoticeStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) retries;
    }

    public WithholdingNotice copy() {
        return new WithholdingNotice(code, title, summary, retries, entityCode, reviewer, tags, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
