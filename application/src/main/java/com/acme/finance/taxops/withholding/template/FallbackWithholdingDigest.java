package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.text.Text;

/** One fallback withholding digest, with what the planners need to act on it. */
public final class FallbackWithholdingDigest {
    private String code;
    private final String name;
    private String title;
    private final double discount;
    private final boolean pinned;
    private final int retries;
    private String summary;
    private final String source;
    private FallbackWithholdingDigestStatus status;

    public FallbackWithholdingDigest(
            String code,
            String name,
            String title,
            double discount,
            boolean pinned,
            int retries,
            String summary,
            String source,
            FallbackWithholdingDigestStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.discount = discount;
        this.pinned = pinned;
        this.retries = retries;
        this.summary = summary;
        this.source = source;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getRetries() {
        return retries;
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

    public FallbackWithholdingDigestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackWithholdingDigestStatus status) {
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

    public boolean canMoveTo(FallbackWithholdingDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FallbackWithholdingDigestStatus.COMPLETED;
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

    public void moveTo(FallbackWithholdingDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback withholding digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netLoad() {
        return Math.round((discount + (double) retries) * 100.0) / 100.0;
    }

    public FallbackWithholdingDigest copy() {
        return new FallbackWithholdingDigest(code, name, title, discount, pinned, retries, summary, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
