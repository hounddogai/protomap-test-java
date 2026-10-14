package com.acme.finance.ops.fpnareplicator;

import com.acme.billing.v1.PaymentTerm;
import com.acme.billing.v1.PaymentTermCalculationServiceGrpc;
import com.acme.billing.v1.QuotePaymentTermRequest;
import com.acme.configuration.v1.ConfigSet;
import com.acme.configuration.v1.ConfigSetServiceGrpc;
import com.acme.configuration.v1.UpdateConfigSetRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.learning.v1.CloneCourseRequest;
import com.acme.learning.v1.CourseServiceGrpc;
import com.acme.learning.v1.CreateCourseRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.learning.v1.CourseService/CloneCourse and hands what it keeps to the target of its kind. */
final class ReplayCourseStatus {
    private ReplayCourseStatus() {}

    /** What the job keeps of each CloneCourse response. */
    record Extract(String status, String name) {}

    /** Where the job hands each item. */
    interface Target {
        void deliver(Extract item);
    }

    /** Sends items to acme.configuration.v1.ConfigSetService. */
    static final class ConfigSetTarget implements Target {
        private final ConfigSetServiceGrpc.ConfigSetServiceBlockingStub stub;

        ConfigSetTarget(ChannelRegistry channels) {
            this.stub = ConfigSetServiceGrpc.newBlockingStub(channels.lookup("acme.configuration.v1.ConfigSetService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.updateConfigSet(UpdateConfigSetRequest.newBuilder()
                    .setConfigSet(ConfigSet.newBuilder().setName(item.status()))
                    .build());
        }
    }

    /** Passes items to acme.learning.v1.CourseService. */
    static final class CourseTarget implements Target {
        private final CourseServiceGrpc.CourseServiceBlockingStub stub;

        CourseTarget(ChannelRegistry channels) {
            this.stub = CourseServiceGrpc.newBlockingStub(channels.lookup("acme.learning.v1.CourseService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.createCourse(CreateCourseRequest.newBuilder().setRequestId(item.status()).build());
        }
    }

    /** Sends items to acme.billing.v1.PaymentTermCalculationService. */
    static final class PaymentTermCalculationTarget implements Target {
        private final PaymentTermCalculationServiceGrpc.PaymentTermCalculationServiceBlockingStub stub;

        PaymentTermCalculationTarget(ChannelRegistry channels) {
            this.stub = PaymentTermCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermCalculationService"));
        }

        @Override
        public void deliver(Extract item) {
            stub.quotePaymentTerm(QuotePaymentTermRequest.newBuilder()
                    .setPaymentTermId(item.status())
                    .setPaymentTerm(PaymentTerm.newBuilder().setPaymentTermId(item.name()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CourseServiceGrpc.newBlockingStub(channels.lookup("acme.learning.v1.CourseService"));
        var reply = reader.cloneCourse(CloneCourseRequest.newBuilder().setRequestId("main-replay-course-status").build());
        Extract item = new Extract(reply.getResult().getStatus(), reply.getCourse().getName());
        Map<String, Supplier<Target>> factories = Map.of(
                "config-set", () -> new ConfigSetTarget(channels),
                "course", () -> new CourseTarget(channels),
                "payment-term-calculation", () -> new PaymentTermCalculationTarget(channels));
        factories.get("payment-term-calculation").get().deliver(item);
    }
}
