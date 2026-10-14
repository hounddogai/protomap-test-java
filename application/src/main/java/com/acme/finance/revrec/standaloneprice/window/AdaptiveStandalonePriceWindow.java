package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A adaptive standalone price window as the standalone price team keeps it. */
public final class AdaptiveStandalonePriceWindow {
    private final String code;
    private String title;
    private String contactEmail;
    private final String description;
    private final int tenorDays;
    private double principal;
    private final List<String> tags;
    private final double approvalLimit;
    private final int windowDays;
    private final double score;
    private AdaptiveStandalonePriceWindowStatus status;

    public AdaptiveStandalonePriceWindow(
            String code,
            String title,
            String contactEmail,
            String description,
            int tenorDays,
            double principal,
            List<String> tags,
            double approvalLimit,
            int windowDays,
            double score,
            AdaptiveStandalonePriceWindowStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.description = description;
        this.tenorDays = tenorDays;
        this.principal = principal;
        this.tags = tags;
        this.approvalLimit = approvalLimit;
        this.windowDays = windowDays;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getDescription() {
        return description;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getScore() {
        return score;
    }

    public AdaptiveStandalonePriceWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveStandalonePriceWindowStatus status) {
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

    public boolean canMoveTo(AdaptiveStandalonePriceWindowStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == AdaptiveStandalonePriceWindowStatus.COMPLETED || next == AdaptiveStandalonePriceWindowStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == AdaptiveStandalonePriceWindowStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveStandalonePriceWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive standalone price window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "adaptive standalone price window", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedExposure() {
        return Math.round((double) tenorDays * principal * 100.0) / 100.0;
    }

    public AdaptiveStandalonePriceWindow copy() {
        return new AdaptiveStandalonePriceWindow(
                code,
                title,
                contactEmail,
                description,
                tenorDays,
                principal,
                tags,
                approvalLimit,
                windowDays,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
