package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a right of use quota and its current status. */
public final class RightOfUseQuota {
    private String code;
    private String title;
    private int graceDays;
    private int retries;
    private String summary;
    private final double ratio;
    private final List<String> tags;
    private RightOfUseQuotaStatus status;

    public RightOfUseQuota(
            String code,
            String title,
            int graceDays,
            int retries,
            String summary,
            double ratio,
            List<String> tags,
            RightOfUseQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.retries = retries;
        this.summary = summary;
        this.ratio = ratio;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getRatio() {
        return ratio;
    }

    public List<String> getTags() {
        return tags;
    }

    public RightOfUseQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseQuotaStatus status) {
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

    public boolean canMoveTo(RightOfUseQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use quota %s cannot move from %s to %s", code, status, next));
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

    public double weightedVolume() {
        return Math.round(((double) graceDays + (double) retries) * 100.0) / 100.0;
    }

    public RightOfUseQuota copy() {
        return new RightOfUseQuota(code, title, graceDays, retries, summary, ratio, tags, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
